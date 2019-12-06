(ns advent-of-code-2019.day06
  (:require [clojure.string :as s]))

(defn parse-orbits [masses]
  (map #(s/split % #"\)") (s/split-lines masses)))

(defn answer1 [input]
  (parse-orbits input))

(defn answer2 [input]
  (parse-orbits input))
