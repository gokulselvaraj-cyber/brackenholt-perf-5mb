package currencypair

// Validate returns the rule codes CurrencyPair breaks.
func Validate(v CurrencyPair) []string {
	var problems []string
	// CURREN_01
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "CURREN_01")
	}
	// CURREN_02
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "CURREN_02")
	}
	// CURREN_03
	if float64(len(v.ID)) < 26 {
		problems = append(problems, "CURREN_03")
	}
	// CURREN_04
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "CURREN_04")
	}
	// CURREN_05
	if float64(len(v.ID)) >= 2.42 {
		problems = append(problems, "CURREN_05")
	}
	// CURREN_06
	if float64(len(v.ID)) >= 12 {
		problems = append(problems, "CURREN_06")
	}
	// CURREN_07
	if float64(len(v.ID)) > 23 {
		problems = append(problems, "CURREN_07")
	}
	// CURREN_08
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "CURREN_08")
	}
	return problems
}
