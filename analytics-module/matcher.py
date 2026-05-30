import os
import psycopg
from psycopg.rows import dict_row
from text_processing import preprocess, informative_terms, vectorize
from metrics import jaccard, cosine, hamming, euclidean

DSN = os.getenv('DATABASE_URL', 'postgresql://postgres:postgres@localhost:5432/digital_skills')


def load_skills():
    with psycopg.connect(DSN, row_factory=dict_row) as conn, conn.cursor() as cur:
        cur.execute("SELECT code, name, scope, level3, level4, level5 FROM standard_skill")
        return cur.fetchall()


def match_text(text: str, limit: int = 10):
    query_tokens = informative_terms(preprocess(text))
    skills = load_skills()
    skill_tokens = {}
    vocabulary = set(query_tokens)
    for s in skills:
        desc = ' '.join(str(s.get(k) or '') for k in ('name','scope','level3','level4','level5'))
        tokens = informative_terms(preprocess(desc))
        skill_tokens[s['code']] = tokens
        vocabulary.update(tokens)
    vocabulary = sorted(vocabulary)
    query_vector = vectorize(query_tokens, vocabulary)
    query_binary = [1 if x else 0 for x in query_vector]

    rows = []
    for s in skills:
        tokens = skill_tokens[s['code']]
        vector = vectorize(tokens, vocabulary)
        binary = [1 if x else 0 for x in vector]
        rows.append({
            'code': s['code'],
            'name': s['name'],
            'jaccard': round(jaccard(set(query_tokens), set(tokens)), 3),
            'cosine': round(cosine(query_vector, vector), 3),
            'hamming_distance': round(hamming(query_binary, binary), 3),
            'euclidean_distance': round(euclidean(query_vector, vector), 3),
        })
    rows.sort(key=lambda x: x['jaccard'], reverse=True)
    return rows[:limit]


if __name__ == '__main__':
    vacancy = "Нужен специалист для управления проектом, анализа требований, проектирования систем и работы с данными."
    print('[INFO] Подключение к API ядра и базе навыков SFIA9...')
    print('[INFO] Выполняется анализ вакансии...')
    print('\nРезультаты сопоставления:')
    print(f"{'№':<3} {'Код':<6} {'Навык SFIA':<35} {'Jaccard':<8} {'Cosine':<8}")
    print('-' * 70)
    for i, row in enumerate(match_text(vacancy), 1):
        print(f"{i:<3} {row['code']:<6} {row['name']:<35} {row['jaccard']:<8} {row['cosine']:<8}")
