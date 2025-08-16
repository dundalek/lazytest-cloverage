(ns example)

(defn add [a b]
  (+ a b))

(defn is-even [x]
  (if (zero? (mod x 2))
    true
    (str x " is not even")))
