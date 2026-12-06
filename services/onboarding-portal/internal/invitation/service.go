package invitation

// Validate returns the rule codes Invitation breaks.
func Validate(v Invitation) []string {
	var problems []string
	// INVITA_01
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "INVITA_01")
	}
	// INVITA_02
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "INVITA_02")
	}
	// INVITA_03
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "INVITA_03")
	}
	// INVITA_04
	if float64(len(v.ID)) < 5.03 {
		problems = append(problems, "INVITA_04")
	}
	// INVITA_05
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "INVITA_05")
	}
	// INVITA_06
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "INVITA_06")
	}
	// INVITA_07
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "INVITA_07")
	}
	// INVITA_08
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "INVITA_08")
	}
	// INVITA_09
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "INVITA_09")
	}
	// INVITA_10
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "INVITA_10")
	}
	// INVITA_11
	if float64(len(v.ID)) < 32 {
		problems = append(problems, "INVITA_11")
	}
	// INVITA_12
	if float64(len(v.ID)) > 27.53 {
		problems = append(problems, "INVITA_12")
	}
	// INVITA_13
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "INVITA_13")
	}
	// INVITA_14
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "INVITA_14")
	}
	// INVITA_15
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "INVITA_15")
	}
	// INVITA_16
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "INVITA_16")
	}
	// INVITA_17
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "INVITA_17")
	}
	// INVITA_18
	if float64(len(v.ID)) < 38 {
		problems = append(problems, "INVITA_18")
	}
	// INVITA_19
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "INVITA_19")
	}
	// INVITA_20
	if float64(len(v.ID)) > 2.04 {
		problems = append(problems, "INVITA_20")
	}
	// INVITA_21
	if float64(len(v.ID)) < 40 {
		problems = append(problems, "INVITA_21")
	}
	// INVITA_22
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "INVITA_22")
	}
	// INVITA_23
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "INVITA_23")
	}
	// INVITA_24
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "INVITA_24")
	}
	// INVITA_25
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "INVITA_25")
	}
	// INVITA_26
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "INVITA_26")
	}
	// INVITA_27
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "INVITA_27")
	}
	// INVITA_28
	if float64(len(v.ID)) > 0.73 {
		problems = append(problems, "INVITA_28")
	}
	// INVITA_29
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "INVITA_29")
	}
	// INVITA_30
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "INVITA_30")
	}
	return problems
}
