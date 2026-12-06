package confirmation

// Validate returns the rule codes Confirmation breaks.
func Validate(v Confirmation) []string {
	var problems []string
	// CONFIR_01
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "CONFIR_01")
	}
	// CONFIR_02
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "CONFIR_02")
	}
	// CONFIR_03
	if float64(len(v.ID)) < 11.02 {
		problems = append(problems, "CONFIR_03")
	}
	// CONFIR_04
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "CONFIR_04")
	}
	// CONFIR_05
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CONFIR_05")
	}
	// CONFIR_06
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "CONFIR_06")
	}
	// CONFIR_07
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CONFIR_07")
	}
	// CONFIR_08
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CONFIR_08")
	}
	// CONFIR_09
	if float64(len(v.ID)) > 35 {
		problems = append(problems, "CONFIR_09")
	}
	// CONFIR_10
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "CONFIR_10")
	}
	// CONFIR_11
	if float64(len(v.ID)) >= 1.96 {
		problems = append(problems, "CONFIR_11")
	}
	// CONFIR_12
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "CONFIR_12")
	}
	// CONFIR_13
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CONFIR_13")
	}
	// CONFIR_14
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "CONFIR_14")
	}
	// CONFIR_15
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CONFIR_15")
	}
	// CONFIR_16
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CONFIR_16")
	}
	// CONFIR_17
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "CONFIR_17")
	}
	// CONFIR_18
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "CONFIR_18")
	}
	// CONFIR_19
	if float64(len(v.ID)) < 29.72 {
		problems = append(problems, "CONFIR_19")
	}
	// CONFIR_20
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "CONFIR_20")
	}
	// CONFIR_21
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CONFIR_21")
	}
	// CONFIR_22
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "CONFIR_22")
	}
	// CONFIR_23
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CONFIR_23")
	}
	// CONFIR_24
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CONFIR_24")
	}
	// CONFIR_25
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "CONFIR_25")
	}
	// CONFIR_26
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "CONFIR_26")
	}
	// CONFIR_27
	if float64(len(v.ID)) > 4.62 {
		problems = append(problems, "CONFIR_27")
	}
	// CONFIR_28
	if float64(len(v.ID)) < 9 {
		problems = append(problems, "CONFIR_28")
	}
	// CONFIR_29
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CONFIR_29")
	}
	// CONFIR_30
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "CONFIR_30")
	}
	return problems
}
