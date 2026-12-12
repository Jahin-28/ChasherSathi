
package com.chashersathi.service;

// Generic Interface:
// I = Input type, অর্থাৎ যে ধরনের তথ্য ইনপুট হিসেবে আসবে।
// O = Output type, অর্থাৎ হিসাবের পর যে ধরনের ফলাফল পাওয়া যাবে।
public interface CalculationService<I, O> {

    // এই Interface ব্যবহার করা প্রতিটি Service-কে
    // calculate() Method তৈরি করতে হবে।
    O calculate(I input);
}
