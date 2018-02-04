(ns advent-of-code-2015.day02
  (:require [clojure.string :as s]
            [clojure.pprint :as pp]
            [clojure.math.combinatorics :as combo]))

(defn parse-box [box-string]
  (rest (re-matches #"([0-9]+)x([0-9]+)x([0-9]+)" box-string)))

(defn calculate-required-area [box]
  (let [combinations (combo/combinations '(1 2 3) 2)
        parsed-boxes (parse-box box)
        areas (->> parsed-boxes
                (#(combo/combinations % 2))
                (map #(map bigint %))
                (mapv #(reduce * %)))]
   (println areas)
   (reduce + (conj (mapv (partial * 2) areas) (apply min areas)))))
