-- Usando una list comprehension si scriva una funzione triples n che calcola tutte le terne
-- pitagoriche (a, b, c) con a < b < c ≤ n, in ordine lessicografico.

triples :: Int -> [(Int,Int,Int)]

triples n | n<=3       = []
          | otherwise  = [(a,b,c) | a<-[1..n-2], b<-[a+1..n-1], c<-[b+1..n], a*a + b*b == c*c]  

--done




