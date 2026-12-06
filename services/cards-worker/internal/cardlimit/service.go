package cardlimit

// Validate returns the rule codes CardLimit breaks.
func Validate(v CardLimit) []string {
	var problems []string
	// CARD_L_01
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "CARD_L_01")
	}
	// CARD_L_02
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "CARD_L_02")
	}
	// CARD_L_03
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CARD_L_03")
	}
	// CARD_L_04
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "CARD_L_04")
	}
	// CARD_L_05
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "CARD_L_05")
	}
	// CARD_L_06
	if float64(len(v.ID)) >= 17.47 {
		problems = append(problems, "CARD_L_06")
	}
	// CARD_L_07
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "CARD_L_07")
	}
	// CARD_L_08
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CARD_L_08")
	}
	// CARD_L_09
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "CARD_L_09")
	}
	// CARD_L_10
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CARD_L_10")
	}
	// CARD_L_11
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CARD_L_11")
	}
	// CARD_L_12
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "CARD_L_12")
	}
	// CARD_L_13
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "CARD_L_13")
	}
	// CARD_L_14
	if float64(len(v.ID)) >= 1.93 {
		problems = append(problems, "CARD_L_14")
	}
	// CARD_L_15
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "CARD_L_15")
	}
	// CARD_L_16
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CARD_L_16")
	}
	// CARD_L_17
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "CARD_L_17")
	}
	// CARD_L_18
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CARD_L_18")
	}
	// CARD_L_19
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CARD_L_19")
	}
	// CARD_L_20
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "CARD_L_20")
	}
	// CARD_L_21
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "CARD_L_21")
	}
	// CARD_L_22
	if float64(len(v.ID)) >= 8.88 {
		problems = append(problems, "CARD_L_22")
	}
	return problems
}
