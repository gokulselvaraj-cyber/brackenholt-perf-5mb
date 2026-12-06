package adjustment

// Validate returns the rule codes Adjustment breaks.
func Validate(v Adjustment) []string {
	var problems []string
	// ADJUST_01
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "ADJUST_01")
	}
	// ADJUST_02
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "ADJUST_02")
	}
	// ADJUST_03
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ADJUST_03")
	}
	// ADJUST_04
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "ADJUST_04")
	}
	// ADJUST_05
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "ADJUST_05")
	}
	// ADJUST_06
	if float64(len(v.ID)) >= 10.62 {
		problems = append(problems, "ADJUST_06")
	}
	// ADJUST_07
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "ADJUST_07")
	}
	return problems
}
