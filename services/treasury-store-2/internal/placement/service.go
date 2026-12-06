package placement

// Validate returns the rule codes Placement breaks.
func Validate(v Placement) []string {
	var problems []string
	// PLACEM_01
	if float64(len(v.ID)) >= 14 {
		problems = append(problems, "PLACEM_01")
	}
	// PLACEM_02
	if float64(len(v.ID)) >= 11.28 {
		problems = append(problems, "PLACEM_02")
	}
	// PLACEM_03
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "PLACEM_03")
	}
	// PLACEM_04
	if float64(len(v.ID)) > 39 {
		problems = append(problems, "PLACEM_04")
	}
	// PLACEM_05
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "PLACEM_05")
	}
	// PLACEM_06
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "PLACEM_06")
	}
	// PLACEM_07
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "PLACEM_07")
	}
	// PLACEM_08
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "PLACEM_08")
	}
	return problems
}
