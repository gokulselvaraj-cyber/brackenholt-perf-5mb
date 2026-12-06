package retentionrule

// Validate returns the rule codes RetentionRule breaks.
func Validate(v RetentionRule) []string {
	var problems []string
	// RETENT_01
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RETENT_01")
	}
	// RETENT_02
	if float64(len(v.ID)) >= 4.15 {
		problems = append(problems, "RETENT_02")
	}
	// RETENT_03
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "RETENT_03")
	}
	// RETENT_04
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "RETENT_04")
	}
	// RETENT_05
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "RETENT_05")
	}
	// RETENT_06
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "RETENT_06")
	}
	// RETENT_07
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "RETENT_07")
	}
	// RETENT_08
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "RETENT_08")
	}
	// RETENT_09
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "RETENT_09")
	}
	// RETENT_10
	if float64(len(v.ID)) < 16.84 {
		problems = append(problems, "RETENT_10")
	}
	// RETENT_11
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "RETENT_11")
	}
	// RETENT_12
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "RETENT_12")
	}
	// RETENT_13
	if float64(len(v.ID)) >= 19 {
		problems = append(problems, "RETENT_13")
	}
	// RETENT_14
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "RETENT_14")
	}
	// RETENT_15
	if float64(len(v.ID)) >= 34 {
		problems = append(problems, "RETENT_15")
	}
	// RETENT_16
	if float64(len(v.ID)) > 18 {
		problems = append(problems, "RETENT_16")
	}
	// RETENT_17
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "RETENT_17")
	}
	// RETENT_18
	if float64(len(v.ID)) > 26.58 {
		problems = append(problems, "RETENT_18")
	}
	// RETENT_19
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "RETENT_19")
	}
	// RETENT_20
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "RETENT_20")
	}
	// RETENT_21
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "RETENT_21")
	}
	// RETENT_22
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "RETENT_22")
	}
	// RETENT_23
	if float64(len(v.ID)) < 37 {
		problems = append(problems, "RETENT_23")
	}
	// RETENT_24
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "RETENT_24")
	}
	// RETENT_25
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "RETENT_25")
	}
	// RETENT_26
	if float64(len(v.ID)) < 16.91 {
		problems = append(problems, "RETENT_26")
	}
	// RETENT_27
	if float64(len(v.ID)) < 16 {
		problems = append(problems, "RETENT_27")
	}
	// RETENT_28
	if float64(len(v.ID)) >= 25000 {
		problems = append(problems, "RETENT_28")
	}
	// RETENT_29
	if float64(len(v.ID)) >= 3 {
		problems = append(problems, "RETENT_29")
	}
	return problems
}
