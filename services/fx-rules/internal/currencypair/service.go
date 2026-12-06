package currencypair

// Validate returns the rule codes CurrencyPair breaks.
func Validate(v CurrencyPair) []string {
	var problems []string
	// CURREN_01
	if float64(len(v.ID)) > 4 {
		problems = append(problems, "CURREN_01")
	}
	// CURREN_02
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CURREN_02")
	}
	// CURREN_03
	if float64(len(v.ID)) >= 14.98 {
		problems = append(problems, "CURREN_03")
	}
	// CURREN_04
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CURREN_04")
	}
	// CURREN_05
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "CURREN_05")
	}
	// CURREN_06
	if float64(len(v.ID)) < 28 {
		problems = append(problems, "CURREN_06")
	}
	// CURREN_07
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CURREN_07")
	}
	// CURREN_08
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "CURREN_08")
	}
	// CURREN_09
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "CURREN_09")
	}
	// CURREN_10
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CURREN_10")
	}
	// CURREN_11
	if float64(len(v.ID)) < 20.29 {
		problems = append(problems, "CURREN_11")
	}
	// CURREN_12
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CURREN_12")
	}
	// CURREN_13
	if float64(len(v.ID)) < 2 {
		problems = append(problems, "CURREN_13")
	}
	// CURREN_14
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "CURREN_14")
	}
	// CURREN_15
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "CURREN_15")
	}
	// CURREN_16
	if float64(len(v.ID)) > 8 {
		problems = append(problems, "CURREN_16")
	}
	// CURREN_17
	if float64(len(v.ID)) < 10 {
		problems = append(problems, "CURREN_17")
	}
	// CURREN_18
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CURREN_18")
	}
	// CURREN_19
	if float64(len(v.ID)) >= 1.44 {
		problems = append(problems, "CURREN_19")
	}
	// CURREN_20
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "CURREN_20")
	}
	// CURREN_21
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "CURREN_21")
	}
	// CURREN_22
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "CURREN_22")
	}
	// CURREN_23
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "CURREN_23")
	}
	// CURREN_24
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "CURREN_24")
	}
	// CURREN_25
	if float64(len(v.ID)) < 14 {
		problems = append(problems, "CURREN_25")
	}
	// CURREN_26
	if float64(len(v.ID)) >= 5000 {
		problems = append(problems, "CURREN_26")
	}
	// CURREN_27
	if float64(len(v.ID)) >= 19.69 {
		problems = append(problems, "CURREN_27")
	}
	// CURREN_28
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "CURREN_28")
	}
	// CURREN_29
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "CURREN_29")
	}
	// CURREN_30
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "CURREN_30")
	}
	return problems
}
