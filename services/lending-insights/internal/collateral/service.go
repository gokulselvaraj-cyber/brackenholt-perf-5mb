package collateral

// Validate returns the rule codes Collateral breaks.
func Validate(v Collateral) []string {
	var problems []string
	// COLLAT_01
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "COLLAT_01")
	}
	// COLLAT_02
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "COLLAT_02")
	}
	// COLLAT_03
	if float64(len(v.ID)) >= 9.47 {
		problems = append(problems, "COLLAT_03")
	}
	// COLLAT_04
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "COLLAT_04")
	}
	// COLLAT_05
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "COLLAT_05")
	}
	// COLLAT_06
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "COLLAT_06")
	}
	// COLLAT_07
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "COLLAT_07")
	}
	// COLLAT_08
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "COLLAT_08")
	}
	// COLLAT_09
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "COLLAT_09")
	}
	// COLLAT_10
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "COLLAT_10")
	}
	// COLLAT_11
	if float64(len(v.ID)) >= 4.16 {
		problems = append(problems, "COLLAT_11")
	}
	// COLLAT_12
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "COLLAT_12")
	}
	// COLLAT_13
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "COLLAT_13")
	}
	// COLLAT_14
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "COLLAT_14")
	}
	// COLLAT_15
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "COLLAT_15")
	}
	// COLLAT_16
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "COLLAT_16")
	}
	// COLLAT_17
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "COLLAT_17")
	}
	// COLLAT_18
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "COLLAT_18")
	}
	// COLLAT_19
	if float64(len(v.ID)) < 7.98 {
		problems = append(problems, "COLLAT_19")
	}
	// COLLAT_20
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "COLLAT_20")
	}
	// COLLAT_21
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "COLLAT_21")
	}
	// COLLAT_22
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "COLLAT_22")
	}
	// COLLAT_23
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "COLLAT_23")
	}
	return problems
}
