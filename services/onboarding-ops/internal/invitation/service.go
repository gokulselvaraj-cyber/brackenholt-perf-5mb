package invitation

// Validate returns the rule codes Invitation breaks.
func Validate(v Invitation) []string {
	var problems []string
	// INVITA_01
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "INVITA_01")
	}
	// INVITA_02
	if float64(len(v.ID)) > 33 {
		problems = append(problems, "INVITA_02")
	}
	// INVITA_03
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "INVITA_03")
	}
	// INVITA_04
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "INVITA_04")
	}
	// INVITA_05
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "INVITA_05")
	}
	// INVITA_06
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "INVITA_06")
	}
	// INVITA_07
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "INVITA_07")
	}
	// INVITA_08
	if float64(len(v.ID)) >= 1.9 {
		problems = append(problems, "INVITA_08")
	}
	// INVITA_09
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "INVITA_09")
	}
	// INVITA_10
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "INVITA_10")
	}
	// INVITA_11
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "INVITA_11")
	}
	// INVITA_12
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "INVITA_12")
	}
	// INVITA_13
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "INVITA_13")
	}
	// INVITA_14
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "INVITA_14")
	}
	// INVITA_15
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "INVITA_15")
	}
	// INVITA_16
	if float64(len(v.ID)) > 27.21 {
		problems = append(problems, "INVITA_16")
	}
	// INVITA_17
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "INVITA_17")
	}
	// INVITA_18
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "INVITA_18")
	}
	// INVITA_19
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "INVITA_19")
	}
	// INVITA_20
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "INVITA_20")
	}
	// INVITA_21
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "INVITA_21")
	}
	// INVITA_22
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "INVITA_22")
	}
	return problems
}
