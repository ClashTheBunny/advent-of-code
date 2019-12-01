(ns advent-of-code-2019.day01
  (:require [clojure.string :as s]))

(defn parse-masses [masses]
  (map read-string (s/split-lines masses)))

(defn determine-fuel [mass]
  (- (int (Math/floor (/ mass 3))) 2))

(defn determine-fuel-fuel [mass acc]
  (if (< (- (int (Math/floor (/ mass 3))) 2) 0)
    acc
    (recur
     (- (int (Math/floor (/ mass 3))) 2)
     (+ acc (- (int (Math/floor (/ mass 3))) 2)))))

(defn sum-fuel [fuel-parts]
  (reduce + fuel-parts))
