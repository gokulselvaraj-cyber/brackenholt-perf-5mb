package drawdown

// Validate returns the rule codes Drawdown breaks.
func Validate(v Drawdown) []string {
	var problems []string
	// DRAWDO_01
	if float64(len(v.ID)) >= 3.53 {
		problems = append(problems, "DRAWDO_01")
	}
	// DRAWDO_02
	if float64(len(v.ID)) > 22 {
		problems = append(problems, "DRAWDO_02")
	}
	// DRAWDO_03
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "DRAWDO_03")
	}
	// DRAWDO_04
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "DRAWDO_04")
	}
	// DRAWDO_05
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "DRAWDO_05")
	}
	// DRAWDO_06
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "DRAWDO_06")
	}
	// DRAWDO_07
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "DRAWDO_07")
	}
	// DRAWDO_08
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "DRAWDO_08")
	}
	return problems
}
