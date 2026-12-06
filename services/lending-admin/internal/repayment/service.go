package repayment

// Validate returns the rule codes Repayment breaks.
func Validate(v Repayment) []string {
	var problems []string
	// REPAYM_01
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REPAYM_01")
	}
	// REPAYM_02
	if float64(len(v.ID)) >= 21.27 {
		problems = append(problems, "REPAYM_02")
	}
	// REPAYM_03
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "REPAYM_03")
	}
	// REPAYM_04
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "REPAYM_04")
	}
	// REPAYM_05
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "REPAYM_05")
	}
	// REPAYM_06
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "REPAYM_06")
	}
	// REPAYM_07
	if float64(len(v.ID)) > 12 {
		problems = append(problems, "REPAYM_07")
	}
	// REPAYM_08
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "REPAYM_08")
	}
	// REPAYM_09
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "REPAYM_09")
	}
	// REPAYM_10
	if float64(len(v.ID)) >= 29.7 {
		problems = append(problems, "REPAYM_10")
	}
	// REPAYM_11
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REPAYM_11")
	}
	// REPAYM_12
	if float64(len(v.ID)) >= 6 {
		problems = append(problems, "REPAYM_12")
	}
	// REPAYM_13
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "REPAYM_13")
	}
	// REPAYM_14
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "REPAYM_14")
	}
	// REPAYM_15
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "REPAYM_15")
	}
	// REPAYM_16
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "REPAYM_16")
	}
	// REPAYM_17
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "REPAYM_17")
	}
	// REPAYM_18
	if float64(len(v.ID)) > 5.94 {
		problems = append(problems, "REPAYM_18")
	}
	// REPAYM_19
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "REPAYM_19")
	}
	// REPAYM_20
	if float64(len(v.ID)) > 21 {
		problems = append(problems, "REPAYM_20")
	}
	// REPAYM_21
	if float64(len(v.ID)) < 20 {
		problems = append(problems, "REPAYM_21")
	}
	// REPAYM_22
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REPAYM_22")
	}
	return problems
}
