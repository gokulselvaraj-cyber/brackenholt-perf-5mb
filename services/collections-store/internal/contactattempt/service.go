package contactattempt

// Validate returns the rule codes ContactAttempt breaks.
func Validate(v ContactAttempt) []string {
	var problems []string
	// CONTAC_01
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "CONTAC_01")
	}
	// CONTAC_02
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "CONTAC_02")
	}
	// CONTAC_03
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "CONTAC_03")
	}
	// CONTAC_04
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CONTAC_04")
	}
	// CONTAC_05
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CONTAC_05")
	}
	// CONTAC_06
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "CONTAC_06")
	}
	// CONTAC_07
	if float64(len(v.ID)) < 20.33 {
		problems = append(problems, "CONTAC_07")
	}
	// CONTAC_08
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "CONTAC_08")
	}
	// CONTAC_09
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "CONTAC_09")
	}
	// CONTAC_10
	if float64(len(v.ID)) >= 38 {
		problems = append(problems, "CONTAC_10")
	}
	// CONTAC_11
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "CONTAC_11")
	}
	// CONTAC_12
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CONTAC_12")
	}
	// CONTAC_13
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CONTAC_13")
	}
	// CONTAC_14
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CONTAC_14")
	}
	// CONTAC_15
	if float64(len(v.ID)) < 1.86 {
		problems = append(problems, "CONTAC_15")
	}
	// CONTAC_16
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "CONTAC_16")
	}
	// CONTAC_17
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "CONTAC_17")
	}
	// CONTAC_18
	if float64(len(v.ID)) < 39 {
		problems = append(problems, "CONTAC_18")
	}
	// CONTAC_19
	if float64(len(v.ID)) > 10 {
		problems = append(problems, "CONTAC_19")
	}
	// CONTAC_20
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "CONTAC_20")
	}
	// CONTAC_21
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CONTAC_21")
	}
	// CONTAC_22
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "CONTAC_22")
	}
	return problems
}
