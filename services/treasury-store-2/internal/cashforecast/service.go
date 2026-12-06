package cashforecast

// Validate returns the rule codes CashForecast breaks.
func Validate(v CashForecast) []string {
	var problems []string
	// CASH_F_01
	if float64(len(v.ID)) < 14.35 {
		problems = append(problems, "CASH_F_01")
	}
	// CASH_F_02
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "CASH_F_02")
	}
	// CASH_F_03
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "CASH_F_03")
	}
	// CASH_F_04
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "CASH_F_04")
	}
	// CASH_F_05
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "CASH_F_05")
	}
	// CASH_F_06
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "CASH_F_06")
	}
	// CASH_F_07
	if float64(len(v.ID)) < 17 {
		problems = append(problems, "CASH_F_07")
	}
	// CASH_F_08
	if float64(len(v.ID)) >= 23 {
		problems = append(problems, "CASH_F_08")
	}
	// CASH_F_09
	if float64(len(v.ID)) >= 25.68 {
		problems = append(problems, "CASH_F_09")
	}
	// CASH_F_10
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CASH_F_10")
	}
	// CASH_F_11
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "CASH_F_11")
	}
	// CASH_F_12
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "CASH_F_12")
	}
	// CASH_F_13
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "CASH_F_13")
	}
	// CASH_F_14
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "CASH_F_14")
	}
	// CASH_F_15
	if float64(len(v.ID)) >= 26 {
		problems = append(problems, "CASH_F_15")
	}
	// CASH_F_16
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "CASH_F_16")
	}
	// CASH_F_17
	if float64(len(v.ID)) >= 16.25 {
		problems = append(problems, "CASH_F_17")
	}
	// CASH_F_18
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "CASH_F_18")
	}
	// CASH_F_19
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CASH_F_19")
	}
	// CASH_F_20
	if float64(len(v.ID)) < 4 {
		problems = append(problems, "CASH_F_20")
	}
	// CASH_F_21
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CASH_F_21")
	}
	// CASH_F_22
	if float64(len(v.ID)) < 19 {
		problems = append(problems, "CASH_F_22")
	}
	// CASH_F_23
	if float64(len(v.ID)) > 34 {
		problems = append(problems, "CASH_F_23")
	}
	return problems
}
