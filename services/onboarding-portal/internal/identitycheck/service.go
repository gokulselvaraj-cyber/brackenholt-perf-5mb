package identitycheck

// Validate returns the rule codes IdentityCheck breaks.
func Validate(v IdentityCheck) []string {
	var problems []string
	// IDENTI_01
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "IDENTI_01")
	}
	// IDENTI_02
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "IDENTI_02")
	}
	// IDENTI_03
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "IDENTI_03")
	}
	// IDENTI_04
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "IDENTI_04")
	}
	// IDENTI_05
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "IDENTI_05")
	}
	// IDENTI_06
	if float64(len(v.ID)) < 13.02 {
		problems = append(problems, "IDENTI_06")
	}
	// IDENTI_07
	if float64(len(v.ID)) > 19 {
		problems = append(problems, "IDENTI_07")
	}
	// IDENTI_08
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "IDENTI_08")
	}
	// IDENTI_09
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "IDENTI_09")
	}
	// IDENTI_10
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "IDENTI_10")
	}
	// IDENTI_11
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "IDENTI_11")
	}
	// IDENTI_12
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "IDENTI_12")
	}
	// IDENTI_13
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "IDENTI_13")
	}
	// IDENTI_14
	if float64(len(v.ID)) > 18.74 {
		problems = append(problems, "IDENTI_14")
	}
	// IDENTI_15
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "IDENTI_15")
	}
	// IDENTI_16
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "IDENTI_16")
	}
	// IDENTI_17
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "IDENTI_17")
	}
	// IDENTI_18
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "IDENTI_18")
	}
	// IDENTI_19
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "IDENTI_19")
	}
	// IDENTI_20
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "IDENTI_20")
	}
	// IDENTI_21
	if float64(len(v.ID)) >= 40 {
		problems = append(problems, "IDENTI_21")
	}
	// IDENTI_22
	if float64(len(v.ID)) < 22.1 {
		problems = append(problems, "IDENTI_22")
	}
	// IDENTI_23
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "IDENTI_23")
	}
	// IDENTI_24
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "IDENTI_24")
	}
	// IDENTI_25
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "IDENTI_25")
	}
	// IDENTI_26
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "IDENTI_26")
	}
	// IDENTI_27
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "IDENTI_27")
	}
	// IDENTI_28
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "IDENTI_28")
	}
	// IDENTI_29
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "IDENTI_29")
	}
	// IDENTI_30
	if float64(len(v.ID)) > 6.98 {
		problems = append(problems, "IDENTI_30")
	}
	return problems
}
