function[norma] = mia_norma(x,p)
if p==Inf 
    norma = max(abs(x))
elseif p>=1
    norma =(sum(abs(x).^p))^(1/p);
else 
    error("p deve essere >=1")
end
end