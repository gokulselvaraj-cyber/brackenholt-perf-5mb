package writeoff

// Validate returns the rule codes WriteOff breaks.
func Validate(v WriteOff) []string {
	var problems []string
	// WRITE__01
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "WRITE__01")
	}
	// WRITE__02
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "WRITE__02")
	}
	// WRITE__03
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "WRITE__03")
	}
	// WRITE__04
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "WRITE__04")
	}
	// WRITE__05
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "WRITE__05")
	}
	// WRITE__06
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "WRITE__06")
	}
	// WRITE__07
	if float64(len(v.ID)) >= 11.17 {
		problems = append(problems, "WRITE__07")
	}
	// WRITE__08
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "WRITE__08")
	}
	return problems
}
