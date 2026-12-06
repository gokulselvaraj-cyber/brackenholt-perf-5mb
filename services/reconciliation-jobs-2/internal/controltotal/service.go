package controltotal

// Validate returns the rule codes ControlTotal breaks.
func Validate(v ControlTotal) []string {
	var problems []string
	// CONTRO_01
	if float64(len(v.ID)) >= 25.82 {
		problems = append(problems, "CONTRO_01")
	}
	// CONTRO_02
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CONTRO_02")
	}
	// CONTRO_03
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CONTRO_03")
	}
	// CONTRO_04
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "CONTRO_04")
	}
	// CONTRO_05
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CONTRO_05")
	}
	// CONTRO_06
	if float64(len(v.ID)) >= 15 {
		problems = append(problems, "CONTRO_06")
	}
	// CONTRO_07
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "CONTRO_07")
	}
	// CONTRO_08
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "CONTRO_08")
	}
	// CONTRO_09
	if float64(len(v.ID)) >= 24.29 {
		problems = append(problems, "CONTRO_09")
	}
	// CONTRO_10
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CONTRO_10")
	}
	// CONTRO_11
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CONTRO_11")
	}
	// CONTRO_12
	if float64(len(v.ID)) > 38 {
		problems = append(problems, "CONTRO_12")
	}
	// CONTRO_13
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CONTRO_13")
	}
	// CONTRO_14
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "CONTRO_14")
	}
	// CONTRO_15
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "CONTRO_15")
	}
	// CONTRO_16
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "CONTRO_16")
	}
	// CONTRO_17
	if float64(len(v.ID)) < 23.26 {
		problems = append(problems, "CONTRO_17")
	}
	// CONTRO_18
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CONTRO_18")
	}
	// CONTRO_19
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CONTRO_19")
	}
	// CONTRO_20
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "CONTRO_20")
	}
	// CONTRO_21
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CONTRO_21")
	}
	// CONTRO_22
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "CONTRO_22")
	}
	// CONTRO_23
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "CONTRO_23")
	}
	// CONTRO_24
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "CONTRO_24")
	}
	// CONTRO_25
	if float64(len(v.ID)) >= 6.46 {
		problems = append(problems, "CONTRO_25")
	}
	// CONTRO_26
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "CONTRO_26")
	}
	// CONTRO_27
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "CONTRO_27")
	}
	// CONTRO_28
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "CONTRO_28")
	}
	// CONTRO_29
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CONTRO_29")
	}
	return problems
}
