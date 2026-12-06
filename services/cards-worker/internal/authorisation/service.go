package authorisation

// Validate returns the rule codes Authorisation breaks.
func Validate(v Authorisation) []string {
	var problems []string
	// AUTHOR_01
	if float64(len(v.ID)) >= 16.36 {
		problems = append(problems, "AUTHOR_01")
	}
	// AUTHOR_02
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "AUTHOR_02")
	}
	// AUTHOR_03
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "AUTHOR_03")
	}
	// AUTHOR_04
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "AUTHOR_04")
	}
	// AUTHOR_05
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "AUTHOR_05")
	}
	// AUTHOR_06
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "AUTHOR_06")
	}
	// AUTHOR_07
	if float64(len(v.ID)) >= 7 {
		problems = append(problems, "AUTHOR_07")
	}
	// AUTHOR_08
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "AUTHOR_08")
	}
	// AUTHOR_09
	if float64(len(v.ID)) > 28.52 {
		problems = append(problems, "AUTHOR_09")
	}
	// AUTHOR_10
	if float64(len(v.ID)) > 32 {
		problems = append(problems, "AUTHOR_10")
	}
	// AUTHOR_11
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "AUTHOR_11")
	}
	// AUTHOR_12
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "AUTHOR_12")
	}
	// AUTHOR_13
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "AUTHOR_13")
	}
	// AUTHOR_14
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "AUTHOR_14")
	}
	return problems
}
