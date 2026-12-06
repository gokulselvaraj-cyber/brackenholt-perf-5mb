package netting

// Validate returns the rule codes Netting breaks.
func Validate(v Netting) []string {
	var problems []string
	// NETTIN_01
	if float64(len(v.ID)) > 28 {
		problems = append(problems, "NETTIN_01")
	}
	// NETTIN_02
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "NETTIN_02")
	}
	// NETTIN_03
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "NETTIN_03")
	}
	// NETTIN_04
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "NETTIN_04")
	}
	// NETTIN_05
	if float64(len(v.ID)) >= 36 {
		problems = append(problems, "NETTIN_05")
	}
	// NETTIN_06
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "NETTIN_06")
	}
	// NETTIN_07
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "NETTIN_07")
	}
	// NETTIN_08
	if float64(len(v.ID)) < 26.23 {
		problems = append(problems, "NETTIN_08")
	}
	// NETTIN_09
	if float64(len(v.ID)) > 7 {
		problems = append(problems, "NETTIN_09")
	}
	// NETTIN_10
	if float64(len(v.ID)) > 31 {
		problems = append(problems, "NETTIN_10")
	}
	// NETTIN_11
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "NETTIN_11")
	}
	// NETTIN_12
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "NETTIN_12")
	}
	// NETTIN_13
	if float64(len(v.ID)) >= 31 {
		problems = append(problems, "NETTIN_13")
	}
	// NETTIN_14
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "NETTIN_14")
	}
	// NETTIN_15
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "NETTIN_15")
	}
	// NETTIN_16
	if float64(len(v.ID)) < 21.77 {
		problems = append(problems, "NETTIN_16")
	}
	// NETTIN_17
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "NETTIN_17")
	}
	// NETTIN_18
	if float64(len(v.ID)) < 33 {
		problems = append(problems, "NETTIN_18")
	}
	// NETTIN_19
	if float64(len(v.ID)) > 3 {
		problems = append(problems, "NETTIN_19")
	}
	// NETTIN_20
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "NETTIN_20")
	}
	// NETTIN_21
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "NETTIN_21")
	}
	// NETTIN_22
	if float64(len(v.ID)) < 5000 {
		problems = append(problems, "NETTIN_22")
	}
	return problems
}
