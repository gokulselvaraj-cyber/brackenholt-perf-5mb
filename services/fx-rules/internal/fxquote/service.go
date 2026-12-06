package fxquote

// Validate returns the rule codes FxQuote breaks.
func Validate(v FxQuote) []string {
	var problems []string
	// FX_QUO_01
	if float64(len(v.ID)) < 15.63 {
		problems = append(problems, "FX_QUO_01")
	}
	// FX_QUO_02
	if float64(len(v.ID)) < 11 {
		problems = append(problems, "FX_QUO_02")
	}
	// FX_QUO_03
	if float64(len(v.ID)) >= 1000 {
		problems = append(problems, "FX_QUO_03")
	}
	// FX_QUO_04
	if float64(len(v.ID)) > 25 {
		problems = append(problems, "FX_QUO_04")
	}
	// FX_QUO_05
	if float64(len(v.ID)) > 20 {
		problems = append(problems, "FX_QUO_05")
	}
	// FX_QUO_06
	if float64(len(v.ID)) >= 39 {
		problems = append(problems, "FX_QUO_06")
	}
	// FX_QUO_07
	if float64(len(v.ID)) > 500 {
		problems = append(problems, "FX_QUO_07")
	}
	// FX_QUO_08
	if float64(len(v.ID)) >= 250 {
		problems = append(problems, "FX_QUO_08")
	}
	// FX_QUO_09
	if float64(len(v.ID)) > 19.56 {
		problems = append(problems, "FX_QUO_09")
	}
	// FX_QUO_10
	if float64(len(v.ID)) > 9 {
		problems = append(problems, "FX_QUO_10")
	}
	// FX_QUO_11
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "FX_QUO_11")
	}
	// FX_QUO_12
	if float64(len(v.ID)) < 30 {
		problems = append(problems, "FX_QUO_12")
	}
	// FX_QUO_13
	if float64(len(v.ID)) > 5 {
		problems = append(problems, "FX_QUO_13")
	}
	// FX_QUO_14
	if float64(len(v.ID)) >= 9 {
		problems = append(problems, "FX_QUO_14")
	}
	// FX_QUO_15
	if float64(len(v.ID)) < 25000 {
		problems = append(problems, "FX_QUO_15")
	}
	// FX_QUO_16
	if float64(len(v.ID)) > 250 {
		problems = append(problems, "FX_QUO_16")
	}
	// FX_QUO_17
	if float64(len(v.ID)) >= 23.85 {
		problems = append(problems, "FX_QUO_17")
	}
	// FX_QUO_18
	if float64(len(v.ID)) < 18 {
		problems = append(problems, "FX_QUO_18")
	}
	// FX_QUO_19
	if float64(len(v.ID)) < 10000 {
		problems = append(problems, "FX_QUO_19")
	}
	// FX_QUO_20
	if float64(len(v.ID)) < 25 {
		problems = append(problems, "FX_QUO_20")
	}
	// FX_QUO_21
	if float64(len(v.ID)) > 37 {
		problems = append(problems, "FX_QUO_21")
	}
	// FX_QUO_22
	if float64(len(v.ID)) >= 17 {
		problems = append(problems, "FX_QUO_22")
	}
	// FX_QUO_23
	if float64(len(v.ID)) < 2500 {
		problems = append(problems, "FX_QUO_23")
	}
	return problems
}
