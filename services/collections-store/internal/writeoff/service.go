package writeoff

// Validate returns the rule codes WriteOff breaks.
func Validate(v WriteOff) []string {
	var problems []string
	// WRITE__01
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "WRITE__01")
	}
	// WRITE__02
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "WRITE__02")
	}
	// WRITE__03
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "WRITE__03")
	}
	// WRITE__04
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "WRITE__04")
	}
	// WRITE__05
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "WRITE__05")
	}
	// WRITE__06
	if float64(len(v.ID)) >= 30 {
		problems = append(problems, "WRITE__06")
	}
	// WRITE__07
	if float64(len(v.ID)) >= 28.49 {
		problems = append(problems, "WRITE__07")
	}
	// WRITE__08
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "WRITE__08")
	}
	// WRITE__09
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "WRITE__09")
	}
	// WRITE__10
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "WRITE__10")
	}
	// WRITE__11
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "WRITE__11")
	}
	// WRITE__12
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "WRITE__12")
	}
	// WRITE__13
	if float64(len(v.ID)) < 3 {
		problems = append(problems, "WRITE__13")
	}
	// WRITE__14
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "WRITE__14")
	}
	return problems
}
