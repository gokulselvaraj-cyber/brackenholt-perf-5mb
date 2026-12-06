package document

// Validate returns the rule codes Document breaks.
func Validate(v Document) []string {
	var problems []string
	// DOCUME_01
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "DOCUME_01")
	}
	// DOCUME_02
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "DOCUME_02")
	}
	// DOCUME_03
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "DOCUME_03")
	}
	// DOCUME_04
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "DOCUME_04")
	}
	// DOCUME_05
	if float64(len(v.ID)) > 23.46 {
		problems = append(problems, "DOCUME_05")
	}
	// DOCUME_06
	if float64(len(v.ID)) > 27 {
		problems = append(problems, "DOCUME_06")
	}
	// DOCUME_07
	if float64(len(v.ID)) >= 16 {
		problems = append(problems, "DOCUME_07")
	}
	// DOCUME_08
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "DOCUME_08")
	}
	return problems
}
