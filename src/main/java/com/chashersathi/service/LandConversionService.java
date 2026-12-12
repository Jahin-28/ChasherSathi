
package com.chashersathi.service;

import org.springframework.stereotype.Service;

import com.chashersathi.model.LandUnit;

@Service
public class LandConversionService {

    public double convert(double amount, LandUnit fromUnit) {

        validateInput(amount, fromUnit);

        return amount * fromUnit.getDecimalValue();
    }

    public double convert(double amount, LandUnit fromUnit, LandUnit toUnit) {

        validateInput(amount, fromUnit);

        if (toUnit == null) {
            throw new IllegalArgumentException("যে এককে রূপান্তর করবেন তা নির্বাচন করুন।");
        }

        double decimalAmount = convert(amount, fromUnit);

        return decimalAmount / toUnit.getDecimalValue();
    }

    private void validateInput(double amount, LandUnit fromUnit) {

        if (!Double.isFinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("জমির পরিমাণ শূন্যের বেশি হতে হবে।");
        }

        if (fromUnit == null) {
            throw new IllegalArgumentException("জমির একক নির্বাচন করতে হবে।");
        }

        if (fromUnit.getDecimalValue() <= 0) {
            throw new IllegalArgumentException("জমির এককের মান সঠিক নয়।");
        }
    }
}
