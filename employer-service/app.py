from flask import Flask, jsonify, request
from db import get_conn, init_db

app = Flask(__name__)
init_db()

@app.post('/roles')
def create_role():
    data = request.get_json(force=True)
    with get_conn() as conn, conn.cursor() as cur:
        cur.execute(
            "INSERT INTO employer_role(code, name, description) VALUES (%s,%s,%s) ON CONFLICT(code) DO UPDATE SET name=EXCLUDED.name, description=EXCLUDED.description",
            (data['code'].upper(), data['name'], data.get('description'))
        )
        cur.execute("DELETE FROM role_skill WHERE role_code=%s", (data['code'].upper(),))
        for item in data.get('skills', []):
            cur.execute("INSERT INTO role_skill(role_code, skill_code, skill_level) VALUES (%s,%s,%s)",
                        (data['code'].upper(), item['code'].upper(), int(item['level'])))
    return jsonify({'status': 'ok', 'code': data['code'].upper()})

@app.get('/roles/<code>')
def get_role(code):
    with get_conn() as conn, conn.cursor() as cur:
        cur.execute("SELECT * FROM employer_role WHERE code=%s", (code.upper(),))
        role = cur.fetchone()
        if not role: return jsonify({'error': 'not found'}), 404
        cur.execute("SELECT skill_code, skill_level FROM role_skill WHERE role_code=%s ORDER BY skill_code", (code.upper(),))
        role['skills'] = cur.fetchall()
        return jsonify(role)

@app.delete('/roles/<code>')
def delete_role(code):
    with get_conn() as conn, conn.cursor() as cur:
        cur.execute("DELETE FROM employer_role WHERE code=%s", (code.upper(),))
    return jsonify({'status': 'deleted'})

@app.post('/metaskills')
def create_metaskill():
    data = request.get_json(force=True)
    with get_conn() as conn, conn.cursor() as cur:
        cur.execute("INSERT INTO employer_metaskill(code, name, description) VALUES (%s,%s,%s) ON CONFLICT(code) DO UPDATE SET name=EXCLUDED.name, description=EXCLUDED.description",
                    (data['code'].upper(), data['name'], data.get('description')))
        cur.execute("DELETE FROM employer_metaskill_role WHERE metaskill_code=%s", (data['code'].upper(),))
        for role_code in data.get('roles', []):
            cur.execute("INSERT INTO employer_metaskill_role(metaskill_code, role_code) VALUES (%s,%s)",
                        (data['code'].upper(), role_code.upper()))
    return jsonify({'status': 'ok', 'code': data['code'].upper()})

@app.get('/metaskills/<code>')
def get_metaskill(code):
    with get_conn() as conn, conn.cursor() as cur:
        cur.execute("SELECT * FROM employer_metaskill WHERE code=%s", (code.upper(),))
        meta = cur.fetchone()
        if not meta: return jsonify({'error': 'not found'}), 404
        cur.execute("SELECT role_code FROM employer_metaskill_role WHERE metaskill_code=%s ORDER BY role_code", (code.upper(),))
        meta['roles'] = [r['role_code'] for r in cur.fetchall()]
        return jsonify(meta)

@app.get('/health')
def health():
    return jsonify({'status': 'ok'})

if __name__ == '__main__':
    app.run(port=5001, debug=True)
