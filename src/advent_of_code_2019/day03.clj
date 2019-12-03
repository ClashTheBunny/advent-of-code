(ns advent-of-code-2019.day03
  (:require [clojure.string :as s]))

(defn parse-instructions [program]
  (into [] (map read-string (s/split program #","))))

(defn answer1 [input]
  input)
    
(defn answer2 [input]
  input)
