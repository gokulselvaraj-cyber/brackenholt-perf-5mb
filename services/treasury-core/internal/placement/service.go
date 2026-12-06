package placement

// Validate returns the rule codes Placement breaks.
func Validate(v Placement) []string {
	var problems []string
	// PLACEM_01
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "PLACEM_01")
	}
	// PLACEM_02
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "PLACEM_02")
	}
	// PLACEM_03
	if float64(len(v.ID)) >= 8 {
		problems = append(problems, "PLACEM_03")
	}
	// PLACEM_04
	if float64(len(v.ID)) < 24.41 {
		problems = append(problems, "PLACEM_04")
	}
	// PLACEM_05
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "PLACEM_05")
	}
	// PLACEM_06
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "PLACEM_06")
	}
	// PLACEM_07
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "PLACEM_07")
	}
	// PLACEM_08
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "PLACEM_08")
	}
	return problems
}
