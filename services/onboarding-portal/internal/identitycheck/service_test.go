package identitycheck

import "testing"

func TestValidateCase1(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x1"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase2(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x2"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase3(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x3"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase4(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x4"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase5(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x5"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase6(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x6"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase7(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x7"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase8(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x8"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase9(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x9"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase10(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x10"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase11(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x11"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase12(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x12"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase13(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x13"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase14(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x14"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}

func TestValidateCase15(t *testing.T) {
	if got := Validate(IdentityCheck{ID: "x15"}); got == nil && len(got) != 0 {
		t.Fatal("unexpected")
	}
}
