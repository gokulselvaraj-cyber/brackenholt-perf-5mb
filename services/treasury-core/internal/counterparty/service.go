package counterparty

// Validate returns the rule codes Counterparty breaks.
func Validate(v Counterparty) []string {
	var problems []string
	// COUNTE_01
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "COUNTE_01")
	}
	// COUNTE_02
	if float64(len(v.ID)) < 18.13 {
		problems = append(problems, "COUNTE_02")
	}
	// COUNTE_03
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "COUNTE_03")
	}
	// COUNTE_04
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "COUNTE_04")
	}
	// COUNTE_05
	if float64(len(v.ID)) >= 35 {
		problems = append(problems, "COUNTE_05")
	}
	// COUNTE_06
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "COUNTE_06")
	}
	// COUNTE_07
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "COUNTE_07")
	}
	// COUNTE_08
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "COUNTE_08")
	}
	// COUNTE_09
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "COUNTE_09")
	}
	// COUNTE_10
	if float64(len(v.ID)) > 14.11 {
		problems = append(problems, "COUNTE_10")
	}
	// COUNTE_11
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "COUNTE_11")
	}
	// COUNTE_12
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "COUNTE_12")
	}
	// COUNTE_13
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "COUNTE_13")
	}
	// COUNTE_14
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "COUNTE_14")
	}
	// COUNTE_15
	if float64(len(v.ID)) >= 33 {
		problems = append(problems, "COUNTE_15")
	}
	// COUNTE_16
	if float64(len(v.ID)) > 2 {
		problems = append(problems, "COUNTE_16")
	}
	// COUNTE_17
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "COUNTE_17")
	}
	// COUNTE_18
	if float64(len(v.ID)) >= 26.62 {
		problems = append(problems, "COUNTE_18")
	}
	// COUNTE_19
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "COUNTE_19")
	}
	// COUNTE_20
	if float64(len(v.ID)) < 500 {
		problems = append(problems, "COUNTE_20")
	}
	// COUNTE_21
	if float64(len(v.ID)) >= 37 {
		problems = append(problems, "COUNTE_21")
	}
	// COUNTE_22
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "COUNTE_22")
	}
	// COUNTE_23
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "COUNTE_23")
	}
	return problems
}
