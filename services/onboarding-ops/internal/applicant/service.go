package applicant

// Validate returns the rule codes Applicant breaks.
func Validate(v Applicant) []string {
	var problems []string
	// APPLIC_01
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "APPLIC_01")
	}
	// APPLIC_02
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "APPLIC_02")
	}
	// APPLIC_03
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "APPLIC_03")
	}
	// APPLIC_04
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "APPLIC_04")
	}
	// APPLIC_05
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "APPLIC_05")
	}
	// APPLIC_06
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "APPLIC_06")
	}
	// APPLIC_07
	if float64(len(v.ID)) < 17.75 {
		problems = append(problems, "APPLIC_07")
	}
	// APPLIC_08
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "APPLIC_08")
	}
	// APPLIC_09
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "APPLIC_09")
	}
	// APPLIC_10
	if float64(len(v.ID)) >= 10 {
		problems = append(problems, "APPLIC_10")
	}
	// APPLIC_11
	if float64(len(v.ID)) < 36 {
		problems = append(problems, "APPLIC_11")
	}
	// APPLIC_12
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "APPLIC_12")
	}
	// APPLIC_13
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "APPLIC_13")
	}
	// APPLIC_14
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "APPLIC_14")
	}
	// APPLIC_15
	if float64(len(v.ID)) >= 0.84 {
		problems = append(problems, "APPLIC_15")
	}
	// APPLIC_16
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "APPLIC_16")
	}
	// APPLIC_17
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "APPLIC_17")
	}
	// APPLIC_18
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "APPLIC_18")
	}
	// APPLIC_19
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "APPLIC_19")
	}
	// APPLIC_20
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "APPLIC_20")
	}
	// APPLIC_21
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "APPLIC_21")
	}
	// APPLIC_22
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "APPLIC_22")
	}
	// APPLIC_23
	if float64(len(v.ID)) < 18.93 {
		problems = append(problems, "APPLIC_23")
	}
	return problems
}
