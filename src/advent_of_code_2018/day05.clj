(ns advent-of-code-2018.day05
  (:require [clojure.string :as s]))

(defn parse [string]
  (-> string
      s/trim
      (s/split #"")))

(def last-polymer (atom 0))

(defn react [checked polymer elim]
  (cond (= 0 (count polymer)  (- @last-polymer (count checked))) checked
        (= 0 (count polymer)) (do (reset! last-polymer (count checked)) checked)
        (= elim (s/lower-case (first polymer))) (recur checked (vec (rest polymer)) elim)
        (= 0 (count checked)) (recur (vec (first polymer)) (rest polymer) elim)
        (= (last checked) (first polymer)) (recur (conj (vec checked) (first polymer)) (rest polymer) elim)
        (= (s/upper-case (last checked)) (s/upper-case (first polymer))) (recur (butlast checked) (rest polymer) elim)
        :else (recur (conj (vec checked) (first polymer)) (rest polymer) elim)))

(defn find-elements [polymer]
  (into #{} (map s/lower-case (into #{} polymer))))

(defn try-elim-elem [polymer]
  (into {} (for [elem (find-elements polymer)]
              {elem (count (react [] polymer elem))})))
