(ns advent-of-code-2017.day21
  (:require [clojure.string :as s]
            [clojure.pprint :as pp]))

(defn normalize [art]
  art)

(defn parse-rules [rule-string]
  (pp/pprint rule-string)
  (->>
    rule-string
    s/split-lines
    (map #(s/split % #" => "))
    (map #(vector (normalize (first %)) (second %)))
    (apply vector)
    (first)))    

(defn generate [rules art steps]
  (if (= 0 steps)
      art
      (do
        (parse-rules rules))))

(defn count-pixels [art]
  art)
  ;(count (s/replace art #"[^#]" "")))
