import pytest
from app.knowledge import chunk_text


def test_chunk_text_preserves_content_and_indexes_chunks():
    source = " ".join(f"word{i}" for i in range(260))
    chunks = chunk_text(source, chunk_size=120, overlap=20)
    assert len(chunks) > 1
    assert [chunk.index for chunk in chunks] == list(range(len(chunks)))
    assert all(len(chunk.text) <= 120 for chunk in chunks)
    assert chunks[0].text.startswith("word0")
    assert chunks[-1].text.endswith("word259")


@pytest.mark.parametrize("size,overlap", [(0, 0), (10, 10), (10, -1)])
def test_chunk_text_rejects_invalid_configuration(size, overlap):
    with pytest.raises(ValueError):
        chunk_text("some content", chunk_size=size, overlap=overlap)


def test_chunk_text_rejects_blank_content():
    with pytest.raises(ValueError):
        chunk_text("  ")
