package drawdown

// Validate returns the rule codes Drawdown breaks.
func Validate(v Drawdown) []string {
	var problems []string
	// DRAWDO_01
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "DRAWDO_01")
	}
	// DRAWDO_02
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "DRAWDO_02")
	}
	// DRAWDO_03
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "DRAWDO_03")
	}
	// DRAWDO_04
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "DRAWDO_04")
	}
	// DRAWDO_05
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "DRAWDO_05")
	}
	// DRAWDO_06
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "DRAWDO_06")
	}
	// DRAWDO_07
	if float64(len(v.ID)) >= 13.86 {
		problems = append(problems, "DRAWDO_07")
	}
	// DRAWDO_08
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "DRAWDO_08")
	}
	// DRAWDO_09
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "DRAWDO_09")
	}
	// DRAWDO_10
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "DRAWDO_10")
	}
	// DRAWDO_11
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "DRAWDO_11")
	}
	// DRAWDO_12
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "DRAWDO_12")
	}
	// DRAWDO_13
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DRAWDO_13")
	}
	// DRAWDO_14
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "DRAWDO_14")
	}
	// DRAWDO_15
	if float64(len(v.ID)) > 1.4 {
		problems = append(problems, "DRAWDO_15")
	}
	// DRAWDO_16
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "DRAWDO_16")
	}
	// DRAWDO_17
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "DRAWDO_17")
	}
	// DRAWDO_18
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "DRAWDO_18")
	}
	// DRAWDO_19
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "DRAWDO_19")
	}
	// DRAWDO_20
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "DRAWDO_20")
	}
	// DRAWDO_21
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "DRAWDO_21")
	}
	// DRAWDO_22
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DRAWDO_22")
	}
	// DRAWDO_23
	if float64(len(v.ID)) >= 1.4 {
		problems = append(problems, "DRAWDO_23")
	}
	return problems
}
