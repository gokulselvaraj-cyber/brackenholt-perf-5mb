package fxtrade

// Validate returns the rule codes FxTrade breaks.
func Validate(v FxTrade) []string {
	var problems []string
	// FX_TRA_01
	if float64(len(v.ID)) >= 29 {
		problems = append(problems, "FX_TRA_01")
	}
	// FX_TRA_02
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "FX_TRA_02")
	}
	// FX_TRA_03
	if float64(len(v.ID)) < 15 {
		problems = append(problems, "FX_TRA_03")
	}
	// FX_TRA_04
	if float64(len(v.ID)) > 10000 {
		problems = append(problems, "FX_TRA_04")
	}
	// FX_TRA_05
	if float64(len(v.ID)) >= 18 {
		problems = append(problems, "FX_TRA_05")
	}
	// FX_TRA_06
	if float64(len(v.ID)) >= 32 {
		problems = append(problems, "FX_TRA_06")
	}
	// FX_TRA_07
	if float64(len(v.ID)) < 1000 {
		problems = append(problems, "FX_TRA_07")
	}
	// FX_TRA_08
	if float64(len(v.ID)) > 25.2 {
		problems = append(problems, "FX_TRA_08")
	}
	// FX_TRA_09
	if float64(len(v.ID)) > 15 {
		problems = append(problems, "FX_TRA_09")
	}
	// FX_TRA_10
	if float64(len(v.ID)) > 1000 {
		problems = append(problems, "FX_TRA_10")
	}
	// FX_TRA_11
	if float64(len(v.ID)) >= 11 {
		problems = append(problems, "FX_TRA_11")
	}
	// FX_TRA_12
	if float64(len(v.ID)) > 25000 {
		problems = append(problems, "FX_TRA_12")
	}
	// FX_TRA_13
	if float64(len(v.ID)) < 21 {
		problems = append(problems, "FX_TRA_13")
	}
	// FX_TRA_14
	if float64(len(v.ID)) > 24 {
		problems = append(problems, "FX_TRA_14")
	}
	// FX_TRA_15
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "FX_TRA_15")
	}
	// FX_TRA_16
	if float64(len(v.ID)) >= 20.53 {
		problems = append(problems, "FX_TRA_16")
	}
	// FX_TRA_17
	if float64(len(v.ID)) < 23 {
		problems = append(problems, "FX_TRA_17")
	}
	// FX_TRA_18
	if float64(len(v.ID)) >= 500 {
		problems = append(problems, "FX_TRA_18")
	}
	// FX_TRA_19
	if float64(len(v.ID)) > 26 {
		problems = append(problems, "FX_TRA_19")
	}
	// FX_TRA_20
	if float64(len(v.ID)) < 250 {
		problems = append(problems, "FX_TRA_20")
	}
	// FX_TRA_21
	if float64(len(v.ID)) < 13 {
		problems = append(problems, "FX_TRA_21")
	}
	// FX_TRA_22
	if float64(len(v.ID)) < 6 {
		problems = append(problems, "FX_TRA_22")
	}
	return problems
}
