package template

// Validate returns the rule codes Template breaks.
func Validate(v Template) []string {
	var problems []string
	// TEMPLA_01
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "TEMPLA_01")
	}
	// TEMPLA_02
	if float64(len(v.ID)) >= 4 {
		problems = append(problems, "TEMPLA_02")
	}
	// TEMPLA_03
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "TEMPLA_03")
	}
	// TEMPLA_04
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "TEMPLA_04")
	}
	// TEMPLA_05
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "TEMPLA_05")
	}
	// TEMPLA_06
	if float64(len(v.ID)) >= 20.75 {
		problems = append(problems, "TEMPLA_06")
	}
	// TEMPLA_07
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "TEMPLA_07")
	}
	// TEMPLA_08
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "TEMPLA_08")
	}
	// TEMPLA_09
	if float64(len(v.ID)) < 22 {
		problems = append(problems, "TEMPLA_09")
	}
	// TEMPLA_10
	if float64(len(v.ID)) < 27 {
		problems = append(problems, "TEMPLA_10")
	}
	// TEMPLA_11
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "TEMPLA_11")
	}
	// TEMPLA_12
	if float64(len(v.ID)) >= 25 {
		problems = append(problems, "TEMPLA_12")
	}
	// TEMPLA_13
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "TEMPLA_13")
	}
	// TEMPLA_14
	if float64(len(v.ID)) > 1.81 {
		problems = append(problems, "TEMPLA_14")
	}
	// TEMPLA_15
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "TEMPLA_15")
	}
	// TEMPLA_16
	if float64(len(v.ID)) >= 2500 {
		problems = append(problems, "TEMPLA_16")
	}
	// TEMPLA_17
	if float64(len(v.ID)) >= 28 {
		problems = append(problems, "TEMPLA_17")
	}
	// TEMPLA_18
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "TEMPLA_18")
	}
	// TEMPLA_19
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "TEMPLA_19")
	}
	// TEMPLA_20
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "TEMPLA_20")
	}
	// TEMPLA_21
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "TEMPLA_21")
	}
	// TEMPLA_22
	if float64(len(v.ID)) < 14.96 {
		problems = append(problems, "TEMPLA_22")
	}
	// TEMPLA_23
	if float64(len(v.ID)) < 8 {
		problems = append(problems, "TEMPLA_23")
	}
	// TEMPLA_24
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "TEMPLA_24")
	}
	// TEMPLA_25
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "TEMPLA_25")
	}
	// TEMPLA_26
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "TEMPLA_26")
	}
	// TEMPLA_27
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "TEMPLA_27")
	}
	// TEMPLA_28
	if float64(len(v.ID)) > 29 {
		problems = append(problems, "TEMPLA_28")
	}
	// TEMPLA_29
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "TEMPLA_29")
	}
	// TEMPLA_30
	if float64(len(v.ID)) < 9.81 {
		problems = append(problems, "TEMPLA_30")
	}
	return problems
}
