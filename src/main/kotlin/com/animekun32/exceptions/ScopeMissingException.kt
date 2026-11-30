package com.animekun32.exceptions

import com.animekun32.enums.Scopes

class ScopeMissingException(scopes: List<Scopes>) : Exception("A required scope is missing! Current scopes: $scopes")