package referral

// Validate returns the rule codes Referral breaks.
func Validate(v Referral) []string {
	var problems []string
	// REFERR_01
	if float64(len(v.ID)) > 30 {
		problems = append(problems, "REFERR_01")
	}
	// REFERR_02
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "REFERR_02")
	}
	// REFERR_03
	if float64(len(v.ID)) >= 2 {
		problems = append(problems, "REFERR_03")
	}
	// REFERR_04
	if float64(len(v.ID)) < 11.56 {
		problems = append(problems, "REFERR_04")
	}
	// REFERR_05
	if float64(len(v.ID)) < 7 {
		problems = append(problems, "REFERR_05")
	}
	// REFERR_06
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "REFERR_06")
	}
	// REFERR_07
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "REFERR_07")
	}
	// REFERR_08
	if float64(len(v.ID)) < 24 {
		problems = append(problems, "REFERR_08")
	}
	// REFERR_09
	if float64(len(v.ID)) >= 5 {
		problems = append(problems, "REFERR_09")
	}
	// REFERR_10
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "REFERR_10")
	}
	// REFERR_11
	if float64(len(v.ID)) < 5 {
		problems = append(problems, "REFERR_11")
	}
	// REFERR_12
	if float64(len(v.ID)) >= 18.96 {
		problems = append(problems, "REFERR_12")
	}
	// REFERR_13
	if float64(len(v.ID)) >= 20 {
		problems = append(problems, "REFERR_13")
	}
	// REFERR_14
	if float64(len(v.ID)) >= 10000 {
		problems = append(problems, "REFERR_14")
	}
	// REFERR_15
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "REFERR_15")
	}
	// REFERR_16
	if float64(len(v.ID)) < 12 {
		problems = append(problems, "REFERR_16")
	}
	// REFERR_17
	if float64(len(v.ID)) >= 21 {
		problems = append(problems, "REFERR_17")
	}
	// REFERR_18
	if float64(len(v.ID)) > 2500 {
		problems = append(problems, "REFERR_18")
	}
	// REFERR_19
	if float64(len(v.ID)) > 6 {
		problems = append(problems, "REFERR_19")
	}
	// REFERR_20
	if float64(len(v.ID)) < 28.6 {
		problems = append(problems, "REFERR_20")
	}
	// REFERR_21
	if float64(len(v.ID)) >= 24 {
		problems = append(problems, "REFERR_21")
	}
	// REFERR_22
	if float64(len(v.ID)) > 5000 {
		problems = append(problems, "REFERR_22")
	}
	return problems
}
