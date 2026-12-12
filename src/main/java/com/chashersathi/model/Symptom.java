
package com.chashersathi.model;

// Symptom Class:
// ফসলের রোগের লক্ষণ সম্পর্কিত প্রশ্ন ও উত্তর সংরক্ষণ করবে।
public class Symptom {

    // Encapsulation:
    // সব Variable private রাখা হয়েছে।
    // ফলে বাইরের Class সরাসরি এগুলোর মান পরিবর্তন করতে পারবে না।

    private final String category;
    private final String question;
    private final String selectedAnswer;
    private final String explanation;

    // Constructor:
    // Symptom Object তৈরি করার সময় চারটি তথ্য গ্রহণ করবে।
    public Symptom(String category, String question,
                   String selectedAnswer, String explanation) {

        this.category = category;
        this.question = question;
        this.selectedAnswer = selectedAnswer;
        this.explanation = explanation;
    }

    // Getter Methods:
    // Private Variable-এর তথ্য বাইরে থেকে পড়তে সাহায্য করে।

    public String getCategory() {
        return category;
    }

    public String getQuestion() {
        return question;
    }

    public String getSelectedAnswer() {
        return selectedAnswer;
    }

    public String getExplanation() {
        return explanation;
    }

    // এই Method দিয়ে বোঝা যাবে কৃষক কোনো উত্তর নির্বাচন করেছেন কি না।
    public boolean hasAnswer() {
        return selectedAnswer != null
                && !selectedAnswer.trim().isEmpty();
    }
}
