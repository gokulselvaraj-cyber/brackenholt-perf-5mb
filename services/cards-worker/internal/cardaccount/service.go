package cardaccount

// Validate returns the rule codes CardAccount breaks.
func Validate(v CardAccount) []string {
	var problems []string
	// CARD_A_01
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "CARD_A_01")
	}
	// CARD_A_02
	if float64(len(v.ID)) > 17 {
		problems = append(problems, "CARD_A_02")
	}
	// CARD_A_03
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CARD_A_03")
	}
	// CARD_A_04
	if float64(len(v.ID)) >= 29.31 {
		problems = append(problems, "CARD_A_04")
	}
	// CARD_A_05
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CARD_A_05")
	}
	// CARD_A_06
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "CARD_A_06")
	}
	// CARD_A_07
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "CARD_A_07")
	}
	// CARD_A_08
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CARD_A_08")
	}
	// CARD_A_09
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "CARD_A_09")
	}
	// CARD_A_10
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "CARD_A_10")
	}
	// CARD_A_11
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CARD_A_11")
	}
	// CARD_A_12
	if float64(len(v.ID)) > 10.49 {
		problems = append(problems, "CARD_A_12")
	}
	// CARD_A_13
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CARD_A_13")
	}
	// CARD_A_14
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "CARD_A_14")
	}
	// CARD_A_15
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "CARD_A_15")
	}
	return problems
}
