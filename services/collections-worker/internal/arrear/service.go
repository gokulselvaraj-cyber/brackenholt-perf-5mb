package arrear

// Validate returns the rule codes Arrear breaks.
func Validate(v Arrear) []string {
	var problems []string
	// ARREAR_01
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "ARREAR_01")
	}
	// ARREAR_02
	if float64(len(v.ID)) > 0.72 {
		problems = append(problems, "ARREAR_02")
	}
	// ARREAR_03
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "ARREAR_03")
	}
	// ARREAR_04
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "ARREAR_04")
	}
	// ARREAR_05
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "ARREAR_05")
	}
	// ARREAR_06
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "ARREAR_06")
	}
	// ARREAR_07
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "ARREAR_07")
	}
	return problems
}
