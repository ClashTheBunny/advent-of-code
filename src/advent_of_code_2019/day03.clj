(ns advent-of-code-2019.day03
  (:require [clojure.string :as s]))

(defn parse-wire-segment [seg]
  {:direction (keyword (str (first seg)))
   :length (read-string (s/join "" (rest seg)))})

(defn parse-wire [wire]
  (-> wire
      (s/split #",")
      (#(map parse-wire-segment %))
      (#(into [] %))))

(defn parse-instructions [program]
  (into [] (map parse-wire (s/split-lines program))))

(defn answer1 [input]
  (parse-instructions input))

(defn answer2 [input]
  input)
