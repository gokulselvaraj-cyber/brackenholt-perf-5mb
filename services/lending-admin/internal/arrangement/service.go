package arrangement

// Validate returns the rule codes Arrangement breaks.
func Validate(v Arrangement) []string {
	var problems []string
	// ARRANG_01
	if float64(len(v.ID)) >= 1.55 {
		problems = append(problems, "ARRANG_01")
	}
	// ARRANG_02
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "ARRANG_02")
	}
	// ARRANG_03
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "ARRANG_03")
	}
	// ARRANG_04
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "ARRANG_04")
	}
	// ARRANG_05
	if float64(len(v.ID)) >= 13 {
		problems = append(problems, "ARRANG_05")
	}
	// ARRANG_06
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "ARRANG_06")
	}
	// ARRANG_07
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "ARRANG_07")
	}
	return problems
}
