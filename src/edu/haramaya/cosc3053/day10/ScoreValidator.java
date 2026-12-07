
package edu.haramaya.cosc3053.day10;

class InvalidScoreException extends Exception {

    public InvalidScoreException(String msg) {
        super(msg);
    }
}

public class ScoreValidator {

    public static double validate(double score)
            throws InvalidScoreException {

        if (!Double.isFinite(score)
                || score < 0
                || score > 100) {

            throw new InvalidScoreException(
                    "Score out of bounds: " + score);
        }

        return score;
    }

    public static void main(String[] args) {

        try {
            double score = validate(105.0);
            System.out.println("Valid score: " + score);

        } catch (InvalidScoreException e) {

            System.out.println(
                    "Caught Expected Exception: " + e.getMessage());

        }
    }
}
