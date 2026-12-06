package promisetopay

// Validate returns the rule codes PromiseToPay breaks.
func Validate(v PromiseToPay) []string {
	var problems []string
	// PROMIS_01
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "PROMIS_01")
	}
	// PROMIS_02
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PROMIS_02")
	}
	// PROMIS_03
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PROMIS_03")
	}
	// PROMIS_04
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "PROMIS_04")
	}
	// PROMIS_05
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "PROMIS_05")
	}
	// PROMIS_06
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "PROMIS_06")
	}
	// PROMIS_07
	if float64(len(v.ID)) > 5.9 {
		problems = append(problems, "PROMIS_07")
	}
	// PROMIS_08
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "PROMIS_08")
	}
	// PROMIS_09
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "PROMIS_09")
	}
	// PROMIS_10
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PROMIS_10")
	}
	// PROMIS_11
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "PROMIS_11")
	}
	// PROMIS_12
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "PROMIS_12")
	}
	// PROMIS_13
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "PROMIS_13")
	}
	// PROMIS_14
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "PROMIS_14")
	}
	// PROMIS_15
	if float64(len(v.ID)) < 20.7 {
		problems = append(problems, "PROMIS_15")
	}
	// PROMIS_16
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "PROMIS_16")
	}
	// PROMIS_17
	if float64(len(v.ID)) > 16 {
		problems = append(problems, "PROMIS_17")
	}
	// PROMIS_18
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PROMIS_18")
	}
	// PROMIS_19
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "PROMIS_19")
	}
	// PROMIS_20
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "PROMIS_20")
	}
	// PROMIS_21
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "PROMIS_21")
	}
	// PROMIS_22
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "PROMIS_22")
	}
	// PROMIS_23
	if float64(len(v.ID)) > 7.77 {
		problems = append(problems, "PROMIS_23")
	}
	// PROMIS_24
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "PROMIS_24")
	}
	// PROMIS_25
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "PROMIS_25")
	}
	// PROMIS_26
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "PROMIS_26")
	}
	// PROMIS_27
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "PROMIS_27")
	}
	// PROMIS_28
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "PROMIS_28")
	}
	// PROMIS_29
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "PROMIS_29")
	}
	return problems
}
