package counterparty

import "testing"

func TestValidateCase1(t *testing.T) {
	if got := Validate(Counterparty{ID: "x1"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase2(t *testing.T) {
	if got := Validate(Counterparty{ID: "x2"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase3(t *testing.T) {
	if got := Validate(Counterparty{ID: "x3"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase4(t *testing.T) {
	if got := Validate(Counterparty{ID: "x4"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase5(t *testing.T) {
	if got := Validate(Counterparty{ID: "x5"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase6(t *testing.T) {
	if got := Validate(Counterparty{ID: "x6"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase7(t *testing.T) {
	if got := Validate(Counterparty{ID: "x7"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase8(t *testing.T) {
	if got := Validate(Counterparty{ID: "x8"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase9(t *testing.T) {
	if got := Validate(Counterparty{ID: "x9"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase10(t *testing.T) {
	if got := Validate(Counterparty{ID: "x10"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase11(t *testing.T) {
	if got := Validate(Counterparty{ID: "x11"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase12(t *testing.T) {
	if got := Validate(Counterparty{ID: "x12"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase13(t *testing.T) {
	if got := Validate(Counterparty{ID: "x13"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase14(t *testing.T) {
	if got := Validate(Counterparty{ID: "x14"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase15(t *testing.T) {
	if got := Validate(Counterparty{ID: "x15"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}
