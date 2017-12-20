(ns advent-of-code-2017.day08
  (:require [clojure.string :as s]
            [clojure.pprint :as pp]
            [clojure.walk :as w]))

(defn parse-8 [instruction-string]
  (->> instruction-string
    s/split-lines
    (map s/trim)
    (map #(re-find #"([^ ]+) ([^ ]+) ([^ ]+) ([^ ]+) ([^ ]+) ([^ ]+) ([^ ]+)" %))))

(defn advent8-1 [instructions]
  (parse-8 instructions))
