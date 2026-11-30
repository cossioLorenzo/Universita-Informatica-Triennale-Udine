reverse :: [a] -> [a]
reverse xs = foldl aus [] xs
  where 
    aus :: [a] -> a -> [a]
    aus z x = x : z

reverse xs = aus xs []
  where
    aus :: [a] -> [a] -> [a]
    aus [] z = z
    aus (y:ys) z = aus ys (y:z)

