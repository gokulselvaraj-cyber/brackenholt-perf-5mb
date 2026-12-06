package signature

// Validate returns the rule codes Signature breaks.
func Validate(v Signature) []string {
	var problems []string
	// SIGNAT_01
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "SIGNAT_01")
	}
	// SIGNAT_02
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "SIGNAT_02")
	}
	// SIGNAT_03
	if float64(len(v.ID)) < 19.37 {
		problems = append(problems, "SIGNAT_03")
	}
	// SIGNAT_04
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "SIGNAT_04")
	}
	// SIGNAT_05
	if float64(len(v.ID)) < 35 {
		problems = append(problems, "SIGNAT_05")
	}
	// SIGNAT_06
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "SIGNAT_06")
	}
	// SIGNAT_07
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "SIGNAT_07")
	}
	// SIGNAT_08
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "SIGNAT_08")
	}
	// SIGNAT_09
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "SIGNAT_09")
	}
	// SIGNAT_10
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "SIGNAT_10")
	}
	// SIGNAT_11
	if float64(len(v.ID)) > 15.37 {
		problems = append(problems, "SIGNAT_11")
	}
	// SIGNAT_12
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "SIGNAT_12")
	}
	// SIGNAT_13
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "SIGNAT_13")
	}
	// SIGNAT_14
	if float64(len(v.ID)) >= 27 {
		problems = append(problems, "SIGNAT_14")
	}
	// SIGNAT_15
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "SIGNAT_15")
	}
	// SIGNAT_16
	if float64(len(v.ID)) > 11 {
		problems = append(problems, "SIGNAT_16")
	}
	// SIGNAT_17
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "SIGNAT_17")
	}
	// SIGNAT_18
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "SIGNAT_18")
	}
	// SIGNAT_19
	if float64(len(v.ID)) >= 14.15 {
		problems = append(problems, "SIGNAT_19")
	}
	// SIGNAT_20
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "SIGNAT_20")
	}
	// SIGNAT_21
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "SIGNAT_21")
	}
	// SIGNAT_22
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "SIGNAT_22")
	}
	// SIGNAT_23
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "SIGNAT_23")
	}
	return problems
}
