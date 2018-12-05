(ns advent-of-code-2018.day05
  (:require [clojure.string :as s]))

(defn parse [string]
  (-> string
      s/trim))

(defn check-letter
 [result current-letter & args]
 (println args)
 (cond
   (and args (= (first args) (s/lower-case current-letter))) result
   (= 0 (count result)) [current-letter]
   (= 32 (Math/abs (- (int (char (last result)))
                      (int current-letter)))) (butlast result)
   :else (conj (vec result) current-letter)))

(defn react
 [checked polymer & args]
 (reduce #(check-letter %1 %2 (first args)) [] (char-array polymer)))

(defn find-elements [polymer]
 (into #{} (map s/lower-case (into #{} polymer))))

(defn try-elim-elem [polymer]
 (into {} (for [elem (find-elements polymer)]
             {elem (count (react [] polymer elem))})))
