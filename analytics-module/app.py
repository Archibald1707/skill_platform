from flask import Flask, jsonify, request
from matcher import match_text

app = Flask(__name__)

@app.post('/match')
def match():
    data = request.get_json(force=True)
    text = data.get('text', '')
    limit = int(data.get('limit', 10))
    return jsonify({'results': match_text(text, limit)})

@app.get('/health')
def health():
    return jsonify({'status': 'ok'})

if __name__ == '__main__':
    app.run(port=5002, debug=True)
