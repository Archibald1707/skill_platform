import math
import re
from collections import Counter

STOP_WORDS = {
    'и','в','во','на','с','со','к','ко','для','по','о','об','от','до','из','за','при','это','как','или','а','но','не','что',
    'the','and','or','for','to','of','in','with','on','a','an','is','are'
}
SYNONYMS = {
    'проект': ['project', 'инициатива'],
    'требование': ['requirements', 'запрос'],
    'безопасность': ['security', 'защита'],
    'данные': ['data', 'информация'],
    'тестирование': ['testing', 'проверка'],
    'архитектура': ['architecture', 'проектирование'],
}


def tokenize(text: str) -> list[str]:
    return re.findall(r"[A-Za-zА-Яа-яЁё0-9]+", text.lower())


def simple_lemma(token: str) -> str:
    # Упрощённая нормализация без внешних словарей. Для дипломного прототипа можно заменить pymorphy2/spacy.
    endings = ('ами','ями','ого','ему','ими','ыми','ая','яя','ое','ее','ые','ие','ый','ий','ой','ам','ям','ах','ях','ов','ев','ом','ем','а','я','ы','и','у','ю','е','о')
    for e in endings:
        if token.endswith(e) and len(token) > len(e) + 3:
            return token[:-len(e)]
    return token


def preprocess(text: str) -> list[str]:
    tokens = [simple_lemma(t) for t in tokenize(text)]
    tokens = [t for t in tokens if t not in STOP_WORDS and len(t) > 2]
    return expand_synonyms(tokens)


def expand_synonyms(tokens: list[str]) -> list[str]:
    result = list(tokens)
    token_set = set(tokens)
    for base, syns in SYNONYMS.items():
        if base in token_set or any(s in token_set for s in syns):
            result.append(base)
            result.extend(syns)
    return result


def informative_terms(tokens: list[str]) -> list[str]:
    if not tokens:
        return []
    counts = Counter(tokens)
    total = sum(counts.values())
    weights = {word: math.log2(1 / (count / total)) for word, count in counts.items()}
    avg = sum((counts[w] / total) * weights[w] for w in counts)
    return [word for word in tokens if weights[word] >= avg]


def vectorize(tokens: list[str], vocabulary: list[str]) -> list[float]:
    counts = Counter(tokens)
    return [float(counts.get(word, 0)) for word in vocabulary]
