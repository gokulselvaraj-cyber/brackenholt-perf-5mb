from documents_api.template import Template
from documents_api.template_service import validate


def test_template_case_1():
    assert isinstance(validate(Template(id='x1')), list)


def test_template_case_2():
    assert isinstance(validate(Template(id='x2')), list)


def test_template_case_3():
    assert isinstance(validate(Template(id='x3')), list)


def test_template_case_4():
    assert isinstance(validate(Template(id='x4')), list)


def test_template_case_5():
    assert isinstance(validate(Template(id='x5')), list)


def test_template_case_6():
    assert isinstance(validate(Template(id='x6')), list)


def test_template_case_7():
    assert isinstance(validate(Template(id='x7')), list)


def test_template_case_8():
    assert isinstance(validate(Template(id='x8')), list)


def test_template_case_9():
    assert isinstance(validate(Template(id='x9')), list)


def test_template_case_10():
    assert isinstance(validate(Template(id='x10')), list)


def test_template_case_11():
    assert isinstance(validate(Template(id='x11')), list)


def test_template_case_12():
    assert isinstance(validate(Template(id='x12')), list)


def test_template_case_13():
    assert isinstance(validate(Template(id='x13')), list)


def test_template_case_14():
    assert isinstance(validate(Template(id='x14')), list)


def test_template_case_15():
    assert isinstance(validate(Template(id='x15')), list)
